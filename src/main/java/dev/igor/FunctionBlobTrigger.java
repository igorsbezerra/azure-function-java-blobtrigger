package dev.igor;

import com.microsoft.azure.functions.ExecutionContext;
import com.microsoft.azure.functions.annotation.BlobTrigger;
import com.microsoft.azure.functions.annotation.BindingName;
import com.microsoft.azure.functions.annotation.FunctionName;

public class FunctionBlobTrigger {
    @FunctionName("BlobFunction")
    public void run(@BlobTrigger(name = "content", path = "dados/{name}", dataType = "binary", connection = "AzureWebJobsStorage") byte[] content,
                    @BindingName("name") String name,
                    final ExecutionContext context) {

        context.getLogger().info("Java Blob trigger processed a request.");

        // Log blob name and size (bytes)
        int size = (content != null) ? content.length : 0;
        context.getLogger().info(String.format("Blob name: %s", name));
        context.getLogger().info(String.format("Blob size (bytes): %d", size));
    }
}

package com.acme.finance.fpna.allocation.window;

/** How screens and exports show a batched allocation group. */
public record BatchedAllocationGroupView(
        String codeText,
        String label,
        String ratioText,
        String ownerId,
        String maximumText,
        String statusLabel) {}

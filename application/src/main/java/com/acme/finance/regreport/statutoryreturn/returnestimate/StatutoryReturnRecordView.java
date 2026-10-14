package com.acme.finance.regreport.statutoryreturn.returnestimate;

/** How screens and exports show a statutory return record. */
public record StatutoryReturnRecordView(
        String codeText,
        String nameText,
        String source,
        String segmentText,
        String channel,
        String pinned,
        String summary,
        String valueDateText,
        String phone,
        String statusLabel) {}

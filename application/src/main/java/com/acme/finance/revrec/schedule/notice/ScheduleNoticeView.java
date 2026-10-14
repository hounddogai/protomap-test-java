package com.acme.finance.revrec.schedule.notice;

/** How screens and exports show a schedule notice. */
public record ScheduleNoticeView(
        String code,
        String nameText,
        String score,
        String margin,
        String summary,
        String valueDate,
        String channelText,
        String revision,
        String segmentText,
        String checksum,
        String quantity,
        String statusLabel) {}

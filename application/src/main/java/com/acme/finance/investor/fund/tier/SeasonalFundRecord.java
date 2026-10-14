package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.text.Text;

/** The record of a seasonal fund record and its current status. */
public final class SeasonalFundRecord {
    private String code;
    private String title;
    private final boolean pinned;
    private String timezone;
    private final double rate;
    private final int priority;
    private final double approvalLimit;
    private final String summary;
    private final double exposure;
    private final double maximum;
    private SeasonalFundRecordStatus status;

    public SeasonalFundRecord(
            String code,
            String title,
            boolean pinned,
            String timezone,
            double rate,
            int priority,
            double approvalLimit,
            String summary,
            double exposure,
            double maximum,
            SeasonalFundRecordStatus status) {
        this.code = code;
        this.title = title;
        this.pinned = pinned;
        this.timezone = timezone;
        this.rate = rate;
        this.priority = priority;
        this.approvalLimit = approvalLimit;
        this.summary = summary;
        this.exposure = exposure;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getRate() {
        return rate;
    }

    public int getPriority() {
        return priority;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getSummary() {
        return summary;
    }

    public double getExposure() {
        return exposure;
    }

    public double getMaximum() {
        return maximum;
    }

    public SeasonalFundRecordStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalFundRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalFundRecordStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == SeasonalFundRecordStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalFundRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal fund record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedVolume() {
        return Math.round((approvalLimit - rate) * 100.0) / 100.0;
    }

    public SeasonalFundRecord copy() {
        return new SeasonalFundRecord(
                code,
                title,
                pinned,
                timezone,
                rate,
                priority,
                approvalLimit,
                summary,
                exposure,
                maximum,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

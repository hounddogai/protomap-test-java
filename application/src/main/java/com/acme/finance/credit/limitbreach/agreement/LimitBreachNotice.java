package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.text.Text;

/** One limit breach notice, with what the planners need to act on it. */
public final class LimitBreachNotice {
    private String code;
    private String label;
    private String checksum;
    private final String region;
    private final double interestRate;
    private int revision;
    private int priority;
    private final String timezone;
    private final int graceDays;
    private final double approvalLimit;
    private LimitBreachNoticeStatus status;

    public LimitBreachNotice(
            String code,
            String label,
            String checksum,
            String region,
            double interestRate,
            int revision,
            int priority,
            String timezone,
            int graceDays,
            double approvalLimit,
            LimitBreachNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.checksum = checksum;
        this.region = region;
        this.interestRate = interestRate;
        this.revision = revision;
        this.priority = priority;
        this.timezone = timezone;
        this.graceDays = graceDays;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getRegion() {
        return region;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public LimitBreachNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LimitBreachNoticeStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == LimitBreachNoticeStatus.READY || next == LimitBreachNoticeStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == LimitBreachNoticeStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netLoad() {
        return Math.round((double) revision * interestRate * 100.0) / 100.0;
    }

    public LimitBreachNotice copy() {
        return new LimitBreachNotice(
                code,
                label,
                checksum,
                region,
                interestRate,
                revision,
                priority,
                timezone,
                graceDays,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}

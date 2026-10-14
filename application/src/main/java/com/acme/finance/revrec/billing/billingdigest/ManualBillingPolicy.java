package com.acme.finance.revrec.billing.billingdigest;

import com.acme.finance.kit.text.Text;

/** One manual billing policy, with what the planners need to act on it. */
public final class ManualBillingPolicy {
    private final String code;
    private final String title;
    private final boolean archived;
    private String timezone;
    private int batchSize;
    private final int tenorDays;
    private ManualBillingPolicyStatus status;

    public ManualBillingPolicy(
            String code,
            String title,
            boolean archived,
            String timezone,
            int batchSize,
            int tenorDays,
            ManualBillingPolicyStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.timezone = timezone;
        this.batchSize = batchSize;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public ManualBillingPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(ManualBillingPolicyStatus status) {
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

    public boolean canMoveTo(ManualBillingPolicyStatus next) {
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
                return next == ManualBillingPolicyStatus.PUBLISHED || next == ManualBillingPolicyStatus.RETIRED;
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

    public void moveTo(ManualBillingPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual billing policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "manual billing policy", code);
    }

    public double adjustedLoad() {
        return Math.round((double) tenorDays * (double) batchSize * 100.0) / 100.0;
    }

    public ManualBillingPolicy copy() {
        return new ManualBillingPolicy(code, title, archived, timezone, batchSize, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

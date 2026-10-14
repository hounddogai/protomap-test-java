package com.acme.finance.regreport.statutoryreturn.cycle;

import com.acme.finance.kit.text.Text;

/** One statutory return policy, with what the planners need to act on it. */
public final class StatutoryReturnPolicy {
    private String code;
    private final String title;
    private final int retries;
    private double ceiling;
    private double margin;
    private final int quantity;
    private int version;
    private final int priority;
    private String checksum;
    private StatutoryReturnPolicyStatus status;

    public StatutoryReturnPolicy(
            String code,
            String title,
            int retries,
            double ceiling,
            double margin,
            int quantity,
            int version,
            int priority,
            String checksum,
            StatutoryReturnPolicyStatus status) {
        this.code = code;
        this.title = title;
        this.retries = retries;
        this.ceiling = ceiling;
        this.margin = margin;
        this.quantity = quantity;
        this.version = version;
        this.priority = priority;
        this.checksum = checksum;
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

    public int getRetries() {
        return retries;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getPriority() {
        return priority;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public StatutoryReturnPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnPolicyStatus status) {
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

    public boolean canMoveTo(StatutoryReturnPolicyStatus next) {
        switch (status) {
            case CREATED -> {
                return next == StatutoryReturnPolicyStatus.VALIDATED || next == StatutoryReturnPolicyStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == StatutoryReturnPolicyStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == StatutoryReturnPolicyStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveVolume() {
        return Math.round(((double) retries - ceiling) * 100.0) / 100.0;
    }

    public StatutoryReturnPolicy copy() {
        return new StatutoryReturnPolicy(
                code,
                title,
                retries,
                ceiling,
                margin,
                quantity,
                version,
                priority,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

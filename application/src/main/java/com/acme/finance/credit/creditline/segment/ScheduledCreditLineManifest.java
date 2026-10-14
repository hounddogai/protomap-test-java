package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.text.Text;

/** A scheduled credit line manifest as the credit line team keeps it. */
public final class ScheduledCreditLineManifest {
    private String code;
    private final String label;
    private int limit;
    private final double score;
    private String invoiceRef;
    private double threshold;
    private final double ratio;
    private final int priority;
    private final String contactEmail;
    private ScheduledCreditLineManifestStatus status;

    public ScheduledCreditLineManifest(
            String code,
            String label,
            int limit,
            double score,
            String invoiceRef,
            double threshold,
            double ratio,
            int priority,
            String contactEmail,
            ScheduledCreditLineManifestStatus status) {
        this.code = code;
        this.label = label;
        this.limit = limit;
        this.score = score;
        this.invoiceRef = invoiceRef;
        this.threshold = threshold;
        this.ratio = ratio;
        this.priority = priority;
        this.contactEmail = contactEmail;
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

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public double getScore() {
        return score;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public double getRatio() {
        return ratio;
    }

    public int getPriority() {
        return priority;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public ScheduledCreditLineManifestStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledCreditLineManifestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledCreditLineManifestStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ScheduledCreditLineManifestStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == ScheduledCreditLineManifestStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledCreditLineManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled credit line manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedLoad() {
        return Math.round((score - (double) priority) * 100.0) / 100.0;
    }

    public ScheduledCreditLineManifest copy() {
        return new ScheduledCreditLineManifest(
                code,
                label,
                limit,
                score,
                invoiceRef,
                threshold,
                ratio,
                priority,
                contactEmail,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

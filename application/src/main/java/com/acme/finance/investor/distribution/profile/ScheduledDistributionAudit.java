package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.text.Text;

/** A scheduled distribution audit as the distribution team keeps it. */
public final class ScheduledDistributionAudit {
    private final String code;
    private final String label;
    private final double score;
    private int version;
    private final int tenorDays;
    private final String checksum;
    private final int bookingDate;
    private final boolean archived;
    private final int retries;
    private final String category;
    private final String invoiceRef;
    private ScheduledDistributionAuditStatus status;

    public ScheduledDistributionAudit(
            String code,
            String label,
            double score,
            int version,
            int tenorDays,
            String checksum,
            int bookingDate,
            boolean archived,
            int retries,
            String category,
            String invoiceRef,
            ScheduledDistributionAuditStatus status) {
        this.code = code;
        this.label = label;
        this.score = score;
        this.version = version;
        this.tenorDays = tenorDays;
        this.checksum = checksum;
        this.bookingDate = bookingDate;
        this.archived = archived;
        this.retries = retries;
        this.category = category;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getScore() {
        return score;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getRetries() {
        return retries;
    }

    public String getCategory() {
        return category;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public ScheduledDistributionAuditStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledDistributionAuditStatus status) {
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

    public boolean canMoveTo(ScheduledDistributionAuditStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == ScheduledDistributionAuditStatus.COMPLETED || next == ScheduledDistributionAuditStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == ScheduledDistributionAuditStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == ScheduledDistributionAuditStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledDistributionAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled distribution audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "scheduled distribution audit", code);
    }

    public double weightedTotal() {
        return Math.round(((double) bookingDate + (double) retries) * 100.0) / 100.0;
    }

    public ScheduledDistributionAudit copy() {
        return new ScheduledDistributionAudit(
                code,
                label,
                score,
                version,
                tenorDays,
                checksum,
                bookingDate,
                archived,
                retries,
                category,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}

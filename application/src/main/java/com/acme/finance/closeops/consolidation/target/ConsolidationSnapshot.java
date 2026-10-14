package com.acme.finance.closeops.consolidation.target;

import com.acme.finance.kit.text.Text;

/** A consolidation snapshot. Its code is unique within a tenant. */
public final class ConsolidationSnapshot {
    private final String code;
    private String label;
    private double approvalLimit;
    private String locale;
    private String source;
    private final double amount;
    private int version;
    private final int bookingDate;
    private int createdAt;
    private final int durationMinutes;
    private ConsolidationSnapshotStatus status;

    public ConsolidationSnapshot(
            String code,
            String label,
            double approvalLimit,
            String locale,
            String source,
            double amount,
            int version,
            int bookingDate,
            int createdAt,
            int durationMinutes,
            ConsolidationSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.approvalLimit = approvalLimit;
        this.locale = locale;
        this.source = source;
        this.amount = amount;
        this.version = version;
        this.bookingDate = bookingDate;
        this.createdAt = createdAt;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public double getAmount() {
        return amount;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public ConsolidationSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationSnapshotStatus status) {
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

    public boolean canMoveTo(ConsolidationSnapshotStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ConsolidationSnapshotStatus.PUBLISHED || next == ConsolidationSnapshotStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ConsolidationSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "consolidation snapshot", code);
    }

    public double weightedValue() {
        return Math.round(((double) bookingDate + amount) * 100.0) / 100.0;
    }

    public ConsolidationSnapshot copy() {
        return new ConsolidationSnapshot(
                code,
                label,
                approvalLimit,
                locale,
                source,
                amount,
                version,
                bookingDate,
                createdAt,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}

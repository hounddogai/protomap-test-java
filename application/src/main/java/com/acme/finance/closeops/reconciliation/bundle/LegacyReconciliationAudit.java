package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.text.Text;

/** A legacy reconciliation audit as the reconciliation team keeps it. */
public final class LegacyReconciliationAudit {
    private String code;
    private String title;
    private final int bookingDate;
    private int endsAt;
    private String channel;
    private String checksum;
    private final String notes;
    private int version;
    private final double threshold;
    private LegacyReconciliationAuditStatus status;

    public LegacyReconciliationAudit(
            String code,
            String title,
            int bookingDate,
            int endsAt,
            String channel,
            String checksum,
            String notes,
            int version,
            double threshold,
            LegacyReconciliationAuditStatus status) {
        this.code = code;
        this.title = title;
        this.bookingDate = bookingDate;
        this.endsAt = endsAt;
        this.channel = channel;
        this.checksum = checksum;
        this.notes = notes;
        this.version = version;
        this.threshold = threshold;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getNotes() {
        return notes;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getThreshold() {
        return threshold;
    }

    public LegacyReconciliationAuditStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyReconciliationAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyReconciliationAuditStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == LegacyReconciliationAuditStatus.APPROVED || next == LegacyReconciliationAuditStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == LegacyReconciliationAuditStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(LegacyReconciliationAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy reconciliation audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netExposure() {
        return Math.round((double) bookingDate * threshold * 100.0) / 100.0;
    }

    public LegacyReconciliationAudit copy() {
        return new LegacyReconciliationAudit(
                code,
                title,
                bookingDate,
                endsAt,
                channel,
                checksum,
                notes,
                version,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}

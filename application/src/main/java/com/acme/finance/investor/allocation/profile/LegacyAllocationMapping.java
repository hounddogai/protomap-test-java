package com.acme.finance.investor.allocation.profile;

import com.acme.finance.kit.text.Text;

/** A legacy allocation mapping as the allocation team keeps it. */
public final class LegacyAllocationMapping {
    private final String code;
    private final String title;
    private final boolean archived;
    private final int batchSize;
    private final String glAccount;
    private final String timezone;
    private final String channel;
    private final int durationMinutes;
    private final String invoiceRef;
    private final int tenorDays;
    private final double floorValue;
    private LegacyAllocationMappingStatus status;

    public LegacyAllocationMapping(
            String code,
            String title,
            boolean archived,
            int batchSize,
            String glAccount,
            String timezone,
            String channel,
            int durationMinutes,
            String invoiceRef,
            int tenorDays,
            double floorValue,
            LegacyAllocationMappingStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.batchSize = batchSize;
        this.glAccount = glAccount;
        this.timezone = timezone;
        this.channel = channel;
        this.durationMinutes = durationMinutes;
        this.invoiceRef = invoiceRef;
        this.tenorDays = tenorDays;
        this.floorValue = floorValue;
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

    public int getBatchSize() {
        return batchSize;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getChannel() {
        return channel;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public LegacyAllocationMappingStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyAllocationMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyAllocationMappingStatus next) {
        switch (status) {
            case OPEN -> {
                return next == LegacyAllocationMappingStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                return next == LegacyAllocationMappingStatus.REOPENED || next == LegacyAllocationMappingStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LegacyAllocationMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy allocation mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "legacy allocation mapping", code);
    }

    public double weightedExposure() {
        return Math.round(((double) tenorDays - floorValue) * 100.0) / 100.0;
    }

    public LegacyAllocationMapping copy() {
        return new LegacyAllocationMapping(
                code,
                title,
                archived,
                batchSize,
                glAccount,
                timezone,
                channel,
                durationMinutes,
                invoiceRef,
                tenorDays,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}

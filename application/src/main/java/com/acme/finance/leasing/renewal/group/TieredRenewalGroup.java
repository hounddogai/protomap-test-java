package com.acme.finance.leasing.renewal.group;

import com.acme.finance.kit.text.Text;

/** The record of a tiered renewal group and its current status. */
public final class TieredRenewalGroup {
    private String code;
    private String title;
    private int updatedAt;
    private String checksum;
    private final boolean active;
    private final String costCenter;
    private final int sequence;
    private TieredRenewalGroupStatus status;

    public TieredRenewalGroup(
            String code,
            String title,
            int updatedAt,
            String checksum,
            boolean active,
            String costCenter,
            int sequence,
            TieredRenewalGroupStatus status) {
        this.code = code;
        this.title = title;
        this.updatedAt = updatedAt;
        this.checksum = checksum;
        this.active = active;
        this.costCenter = costCenter;
        this.sequence = sequence;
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

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public boolean isActive() {
        return active;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getSequence() {
        return sequence;
    }

    public TieredRenewalGroupStatus getStatus() {
        return status;
    }

    public void setStatus(TieredRenewalGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredRenewalGroupStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == TieredRenewalGroupStatus.PENDING || next == TieredRenewalGroupStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == TieredRenewalGroupStatus.ACTIVE;
            }
            case ACTIVE -> {
                return next == TieredRenewalGroupStatus.SUSPENDED || next == TieredRenewalGroupStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == TieredRenewalGroupStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(TieredRenewalGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered renewal group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedLoad() {
        return Math.round((double) updatedAt * (double) sequence * 100.0) / 100.0;
    }

    public TieredRenewalGroup copy() {
        return new TieredRenewalGroup(code, title, updatedAt, checksum, active, costCenter, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

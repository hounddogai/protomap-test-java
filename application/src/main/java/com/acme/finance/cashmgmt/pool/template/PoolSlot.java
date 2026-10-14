package com.acme.finance.cashmgmt.pool.template;

import com.acme.finance.kit.text.Text;

/** A pool slot. Its code is unique within a tenant. */
public final class PoolSlot {
    private String code;
    private final String title;
    private final String costCenter;
    private double rate;
    private int endsAt;
    private String ownerId;
    private final String segment;
    private final String phone;
    private int graceDays;
    private final String externalRef;
    private PoolSlotStatus status;

    public PoolSlot(
            String code,
            String title,
            String costCenter,
            double rate,
            int endsAt,
            String ownerId,
            String segment,
            String phone,
            int graceDays,
            String externalRef,
            PoolSlotStatus status) {
        this.code = code;
        this.title = title;
        this.costCenter = costCenter;
        this.rate = rate;
        this.endsAt = endsAt;
        this.ownerId = ownerId;
        this.segment = segment;
        this.phone = phone;
        this.graceDays = graceDays;
        this.externalRef = externalRef;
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

    public String getCostCenter() {
        return costCenter;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getSegment() {
        return segment;
    }

    public String getPhone() {
        return phone;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public PoolSlotStatus getStatus() {
        return status;
    }

    public void setStatus(PoolSlotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PoolSlotStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == PoolSlotStatus.REVOKED || next == PoolSlotStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == PoolSlotStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PoolSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedExposure() {
        return Math.round(((double) endsAt + (double) graceDays) * 100.0) / 100.0;
    }

    public PoolSlot copy() {
        return new PoolSlot(
                code,
                title,
                costCenter,
                rate,
                endsAt,
                ownerId,
                segment,
                phone,
                graceDays,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}

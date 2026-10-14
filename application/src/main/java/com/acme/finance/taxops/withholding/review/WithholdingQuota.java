package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.text.Text;

/** A withholding quota as the withholding team keeps it. */
public final class WithholdingQuota {
    private String code;
    private String name;
    private final boolean visible;
    private final String unit;
    private int endsAt;
    private WithholdingQuotaStatus status;

    public WithholdingQuota(
            String code,
            String name,
            boolean visible,
            String unit,
            int endsAt,
            WithholdingQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.visible = visible;
        this.unit = unit;
        this.endsAt = endsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getUnit() {
        return unit;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public WithholdingQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingQuotaStatus status) {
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

    public boolean canMoveTo(WithholdingQuotaStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == WithholdingQuotaStatus.PENDING || next == WithholdingQuotaStatus.ACTIVE;
            }
            case PENDING -> {
                return next == WithholdingQuotaStatus.ACTIVE;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == WithholdingQuotaStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(WithholdingQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double measuredValue() {
        return (double) endsAt;
    }

    public WithholdingQuota copy() {
        return new WithholdingQuota(code, name, visible, unit, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}

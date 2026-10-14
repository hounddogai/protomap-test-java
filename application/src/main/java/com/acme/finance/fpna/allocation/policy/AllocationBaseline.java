package com.acme.finance.fpna.allocation.policy;

import com.acme.finance.kit.text.Text;

/** A allocation baseline as the allocation team keeps it. */
public final class AllocationBaseline {
    private final String code;
    private final String name;
    private final String costCenter;
    private final double amount;
    private final String phone;
    private final String unit;
    private final String timezone;
    private final int windowDays;
    private final String locale;
    private final String ledgerCode;
    private AllocationBaselineStatus status;

    public AllocationBaseline(
            String code,
            String name,
            String costCenter,
            double amount,
            String phone,
            String unit,
            String timezone,
            int windowDays,
            String locale,
            String ledgerCode,
            AllocationBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.costCenter = costCenter;
        this.amount = amount;
        this.phone = phone;
        this.unit = unit;
        this.timezone = timezone;
        this.windowDays = windowDays;
        this.locale = locale;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getAmount() {
        return amount;
    }

    public String getPhone() {
        return phone;
    }

    public String getUnit() {
        return unit;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getLocale() {
        return locale;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public AllocationBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationBaselineStatus status) {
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

    public boolean canMoveTo(AllocationBaselineStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == AllocationBaselineStatus.APPROVED || next == AllocationBaselineStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == AllocationBaselineStatus.REJECTED || next == AllocationBaselineStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == AllocationBaselineStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(AllocationBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedLoad() {
        return Math.round((double) windowDays * amount * 100.0) / 100.0;
    }

    public AllocationBaseline copy() {
        return new AllocationBaseline(
                code,
                name,
                costCenter,
                amount,
                phone,
                unit,
                timezone,
                windowDays,
                locale,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}

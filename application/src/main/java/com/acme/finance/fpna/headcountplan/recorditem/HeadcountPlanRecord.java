package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.text.Text;

/** One headcount plan record, with what the planners need to act on it. */
public final class HeadcountPlanRecord {
    private String code;
    private String label;
    private final String counterparty;
    private String phone;
    private double budget;
    private final double interestRate;
    private final int tenorDays;
    private int endsAt;
    private HeadcountPlanRecordStatus status;

    public HeadcountPlanRecord(
            String code,
            String label,
            String counterparty,
            String phone,
            double budget,
            double interestRate,
            int tenorDays,
            int endsAt,
            HeadcountPlanRecordStatus status) {
        this.code = code;
        this.label = label;
        this.counterparty = counterparty;
        this.phone = phone;
        this.budget = budget;
        this.interestRate = interestRate;
        this.tenorDays = tenorDays;
        this.endsAt = endsAt;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public HeadcountPlanRecordStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanRecordStatus status) {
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

    public boolean canMoveTo(HeadcountPlanRecordStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == HeadcountPlanRecordStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "headcount plan record", code);
    }

    public double effectiveLoad() {
        return Math.round((budget - (double) tenorDays) * 100.0) / 100.0;
    }

    public HeadcountPlanRecord copy() {
        return new HeadcountPlanRecord(
                code,
                label,
                counterparty,
                phone,
                budget,
                interestRate,
                tenorDays,
                endsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

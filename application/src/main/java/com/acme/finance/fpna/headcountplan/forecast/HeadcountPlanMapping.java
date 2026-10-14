package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.text.Text;

/** A headcount plan mapping as the headcount plan team keeps it. */
public final class HeadcountPlanMapping {
    private String code;
    private String name;
    private double interestRate;
    private final int priority;
    private double exposure;
    private double rate;
    private HeadcountPlanMappingStatus status;

    public HeadcountPlanMapping(
            String code,
            String name,
            double interestRate,
            int priority,
            double exposure,
            double rate,
            HeadcountPlanMappingStatus status) {
        this.code = code;
        this.name = name;
        this.interestRate = interestRate;
        this.priority = priority;
        this.exposure = exposure;
        this.rate = rate;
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

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getPriority() {
        return priority;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public HeadcountPlanMappingStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanMappingStatus status) {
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

    public boolean canMoveTo(HeadcountPlanMappingStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == HeadcountPlanMappingStatus.GRANTED || next == HeadcountPlanMappingStatus.REVOKED;
            }
            case GRANTED -> {
                return next == HeadcountPlanMappingStatus.REVOKED || next == HeadcountPlanMappingStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedExposure() {
        return Math.round((rate - exposure) * 100.0) / 100.0;
    }

    public HeadcountPlanMapping copy() {
        return new HeadcountPlanMapping(code, name, interestRate, priority, exposure, rate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

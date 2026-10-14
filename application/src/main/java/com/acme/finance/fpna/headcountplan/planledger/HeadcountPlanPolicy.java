package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.text.Text;

/** One headcount plan policy, with what the planners need to act on it. */
public final class HeadcountPlanPolicy {
    private String code;
    private final String title;
    private String checksum;
    private double exposure;
    private final boolean active;
    private double weight;
    private double floorValue;
    private HeadcountPlanPolicyStatus status;

    public HeadcountPlanPolicy(
            String code,
            String title,
            String checksum,
            double exposure,
            boolean active,
            double weight,
            double floorValue,
            HeadcountPlanPolicyStatus status) {
        this.code = code;
        this.title = title;
        this.checksum = checksum;
        this.exposure = exposure;
        this.active = active;
        this.weight = weight;
        this.floorValue = floorValue;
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

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public boolean isActive() {
        return active;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public HeadcountPlanPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanPolicyStatus status) {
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

    public boolean canMoveTo(HeadcountPlanPolicyStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == HeadcountPlanPolicyStatus.APPROVED || next == HeadcountPlanPolicyStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == HeadcountPlanPolicyStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "headcount plan policy", code);
    }

    public double effectiveExposure() {
        return Math.round(exposure * floorValue * 100.0) / 100.0;
    }

    public HeadcountPlanPolicy copy() {
        return new HeadcountPlanPolicy(code, title, checksum, exposure, active, weight, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

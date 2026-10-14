package com.acme.finance.fpna.scenario.estimate;

import com.acme.finance.kit.text.Text;

/** The record of a regional scenario schedule and its current status. */
public final class RegionalScenarioSchedule {
    private final String code;
    private String label;
    private double ratio;
    private final boolean approved;
    private String category;
    private final double ceiling;
    private int expiresAt;
    private final String costCenter;
    private final double discount;
    private RegionalScenarioScheduleStatus status;

    public RegionalScenarioSchedule(
            String code,
            String label,
            double ratio,
            boolean approved,
            String category,
            double ceiling,
            int expiresAt,
            String costCenter,
            double discount,
            RegionalScenarioScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.ratio = ratio;
        this.approved = approved;
        this.category = category;
        this.ceiling = ceiling;
        this.expiresAt = expiresAt;
        this.costCenter = costCenter;
        this.discount = discount;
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

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getDiscount() {
        return discount;
    }

    public RegionalScenarioScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalScenarioScheduleStatus status) {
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

    public boolean canMoveTo(RegionalScenarioScheduleStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == RegionalScenarioScheduleStatus.EXPIRED;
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

    public void moveTo(RegionalScenarioScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional scenario schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netValue() {
        return Math.round((ceiling + (double) expiresAt) * 100.0) / 100.0;
    }

    public RegionalScenarioSchedule copy() {
        return new RegionalScenarioSchedule(
                code,
                label,
                ratio,
                approved,
                category,
                ceiling,
                expiresAt,
                costCenter,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}

package com.acme.finance.taxops.provision.schedule;

import com.acme.finance.kit.text.Text;

/** One provision agreement, with what the planners need to act on it. */
public final class ProvisionAgreement {
    private String code;
    private String name;
    private double floorValue;
    private int endsAt;
    private final int quantity;
    private final String costCenter;
    private final int createdAt;
    private String summary;
    private final double margin;
    private final int limit;
    private ProvisionAgreementStatus status;

    public ProvisionAgreement(
            String code,
            String name,
            double floorValue,
            int endsAt,
            int quantity,
            String costCenter,
            int createdAt,
            String summary,
            double margin,
            int limit,
            ProvisionAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.floorValue = floorValue;
        this.endsAt = endsAt;
        this.quantity = quantity;
        this.costCenter = costCenter;
        this.createdAt = createdAt;
        this.summary = summary;
        this.margin = margin;
        this.limit = limit;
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

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public double getMargin() {
        return margin;
    }

    public int getLimit() {
        return limit;
    }

    public ProvisionAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionAgreementStatus status) {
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

    public boolean canMoveTo(ProvisionAgreementStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == ProvisionAgreementStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ProvisionAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "provision agreement", code);
    }

    public double effectiveValue() {
        return Math.round(((double) limit - (double) quantity) * 100.0) / 100.0;
    }

    public ProvisionAgreement copy() {
        return new ProvisionAgreement(
                code,
                name,
                floorValue,
                endsAt,
                quantity,
                costCenter,
                createdAt,
                summary,
                margin,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

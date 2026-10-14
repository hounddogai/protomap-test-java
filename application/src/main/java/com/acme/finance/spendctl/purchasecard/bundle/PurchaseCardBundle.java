package com.acme.finance.spendctl.purchasecard.bundle;

import com.acme.finance.kit.text.Text;

/** The record of a purchase card bundle and its current status. */
public final class PurchaseCardBundle {
    private String code;
    private String title;
    private final String label;
    private double weight;
    private final String description;
    private final double fxRate;
    private double floorValue;
    private PurchaseCardBundleStatus status;

    public PurchaseCardBundle(
            String code,
            String title,
            String label,
            double weight,
            String description,
            double fxRate,
            double floorValue,
            PurchaseCardBundleStatus status) {
        this.code = code;
        this.title = title;
        this.label = label;
        this.weight = weight;
        this.description = description;
        this.fxRate = fxRate;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLabel() {
        return label;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getDescription() {
        return description;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public PurchaseCardBundleStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardBundleStatus status) {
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

    public boolean canMoveTo(PurchaseCardBundleStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PurchaseCardBundleStatus.IN_REVIEW || next == PurchaseCardBundleStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == PurchaseCardBundleStatus.RESOLVED || next == PurchaseCardBundleStatus.ARCHIVED;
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
                return next == PurchaseCardBundleStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "purchase card bundle", code);
    }

    public double adjustedExposure() {
        return Math.round(weight * floorValue * 100.0) / 100.0;
    }

    public PurchaseCardBundle copy() {
        return new PurchaseCardBundle(code, title, label, weight, description, fxRate, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.text.Text;

/** The record of a pending accrual manifest and its current status. */
public final class PendingAccrualManifest {
    private final String code;
    private final String title;
    private final String notes;
    private double minimum;
    private double exposure;
    private String name;
    private double taxRate;
    private double margin;
    private final double rate;
    private final String reviewer;
    private PendingAccrualManifestStatus status;

    public PendingAccrualManifest(
            String code,
            String title,
            String notes,
            double minimum,
            double exposure,
            String name,
            double taxRate,
            double margin,
            double rate,
            String reviewer,
            PendingAccrualManifestStatus status) {
        this.code = code;
        this.title = title;
        this.notes = notes;
        this.minimum = minimum;
        this.exposure = exposure;
        this.name = name;
        this.taxRate = taxRate;
        this.margin = margin;
        this.rate = rate;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getNotes() {
        return notes;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public double getRate() {
        return rate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public PendingAccrualManifestStatus getStatus() {
        return status;
    }

    public void setStatus(PendingAccrualManifestStatus status) {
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

    public boolean canMoveTo(PendingAccrualManifestStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PendingAccrualManifestStatus.REJECTED;
            }
            case APPROVED -> {
                return next == PendingAccrualManifestStatus.REJECTED;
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

    public void moveTo(PendingAccrualManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending accrual manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedValue() {
        return Math.round(minimum * taxRate * 100.0) / 100.0;
    }

    public PendingAccrualManifest copy() {
        return new PendingAccrualManifest(
                code,
                title,
                notes,
                minimum,
                exposure,
                name,
                taxRate,
                margin,
                rate,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

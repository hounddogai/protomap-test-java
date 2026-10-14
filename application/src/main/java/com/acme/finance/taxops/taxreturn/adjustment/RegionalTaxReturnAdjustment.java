package com.acme.finance.taxops.taxreturn.adjustment;

import com.acme.finance.kit.text.Text;

/** A regional tax return adjustment as the tax return team keeps it. */
public final class RegionalTaxReturnAdjustment {
    private String code;
    private String title;
    private final double minimum;
    private final String glAccount;
    private String entityCode;
    private final String invoiceRef;
    private final String unit;
    private double exposure;
    private double threshold;
    private RegionalTaxReturnAdjustmentStatus status;

    public RegionalTaxReturnAdjustment(
            String code,
            String title,
            double minimum,
            String glAccount,
            String entityCode,
            String invoiceRef,
            String unit,
            double exposure,
            double threshold,
            RegionalTaxReturnAdjustmentStatus status) {
        this.code = code;
        this.title = title;
        this.minimum = minimum;
        this.glAccount = glAccount;
        this.entityCode = entityCode;
        this.invoiceRef = invoiceRef;
        this.unit = unit;
        this.exposure = exposure;
        this.threshold = threshold;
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

    public double getMinimum() {
        return minimum;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getUnit() {
        return unit;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public RegionalTaxReturnAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalTaxReturnAdjustmentStatus status) {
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

    public boolean canMoveTo(RegionalTaxReturnAdjustmentStatus next) {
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
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == RegionalTaxReturnAdjustmentStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RegionalTaxReturnAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional tax return adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "regional tax return adjustment", code);
    }

    public double weightedTotal() {
        return Math.round((exposure + threshold) * 100.0) / 100.0;
    }

    public RegionalTaxReturnAdjustment copy() {
        return new RegionalTaxReturnAdjustment(
                code,
                title,
                minimum,
                glAccount,
                entityCode,
                invoiceRef,
                unit,
                exposure,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}

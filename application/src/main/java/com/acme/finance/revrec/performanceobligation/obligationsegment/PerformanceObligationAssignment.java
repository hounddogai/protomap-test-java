package com.acme.finance.revrec.performanceobligation.obligationsegment;

import com.acme.finance.kit.text.Text;

/** A performance obligation assignment. Its code is unique within a tenant. */
public final class PerformanceObligationAssignment {
    private String code;
    private final String name;
    private final double ratio;
    private int valueDate;
    private final String locale;
    private String region;
    private int updatedAt;
    private double taxRate;
    private final double threshold;
    private final String checksum;
    private final double discount;
    private PerformanceObligationAssignmentStatus status;

    public PerformanceObligationAssignment(
            String code,
            String name,
            double ratio,
            int valueDate,
            String locale,
            String region,
            int updatedAt,
            double taxRate,
            double threshold,
            String checksum,
            double discount,
            PerformanceObligationAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.ratio = ratio;
        this.valueDate = valueDate;
        this.locale = locale;
        this.region = region;
        this.updatedAt = updatedAt;
        this.taxRate = taxRate;
        this.threshold = threshold;
        this.checksum = checksum;
        this.discount = discount;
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

    public double getRatio() {
        return ratio;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public String getLocale() {
        return locale;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getDiscount() {
        return discount;
    }

    public PerformanceObligationAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationAssignmentStatus status) {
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

    public boolean canMoveTo(PerformanceObligationAssignmentStatus next) {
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
                return next == PerformanceObligationAssignmentStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == PerformanceObligationAssignmentStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveExposure() {
        return Math.round(discount * taxRate * 100.0) / 100.0;
    }

    public PerformanceObligationAssignment copy() {
        return new PerformanceObligationAssignment(
                code,
                name,
                ratio,
                valueDate,
                locale,
                region,
                updatedAt,
                taxRate,
                threshold,
                checksum,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}

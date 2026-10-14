package com.acme.finance.taxops.provision.allocation;

import com.acme.finance.kit.text.Text;

/** A provision allocation as the provision team keeps it. */
public final class ProvisionAllocation {
    private final String code;
    private String title;
    private String country;
    private String region;
    private double taxRate;
    private final int priority;
    private int valueDate;
    private ProvisionAllocationStatus status;

    public ProvisionAllocation(
            String code,
            String title,
            String country,
            String region,
            double taxRate,
            int priority,
            int valueDate,
            ProvisionAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.country = country;
        this.region = region;
        this.taxRate = taxRate;
        this.priority = priority;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public int getPriority() {
        return priority;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public ProvisionAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionAllocationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ProvisionAllocationStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ProvisionAllocationStatus.WARMING || next == ProvisionAllocationStatus.STOPPED;
            }
            case WARMING -> {
                return next == ProvisionAllocationStatus.DRAINING;
            }
            case READY -> {
                return next == ProvisionAllocationStatus.DRAINING || next == ProvisionAllocationStatus.STOPPED;
            }
            case DRAINING -> {
                return next == ProvisionAllocationStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ProvisionAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "provision allocation", code);
    }

    public double projectedValue() {
        return Math.round((double) valueDate * taxRate * 100.0) / 100.0;
    }

    public ProvisionAllocation copy() {
        return new ProvisionAllocation(code, title, country, region, taxRate, priority, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}

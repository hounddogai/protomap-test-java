package com.acme.finance.taxops.filing.request;

import com.acme.finance.kit.text.Text;

/** The record of a filing metric and its current status. */
public final class FilingMetric {
    private String code;
    private String name;
    private double weight;
    private final int graceDays;
    private String externalRef;
    private final boolean visible;
    private final String fiscalPeriod;
    private final String glAccount;
    private final int capacity;
    private final String invoiceRef;
    private final double budget;
    private FilingMetricStatus status;

    public FilingMetric(
            String code,
            String name,
            double weight,
            int graceDays,
            String externalRef,
            boolean visible,
            String fiscalPeriod,
            String glAccount,
            int capacity,
            String invoiceRef,
            double budget,
            FilingMetricStatus status) {
        this.code = code;
        this.name = name;
        this.weight = weight;
        this.graceDays = graceDays;
        this.externalRef = externalRef;
        this.visible = visible;
        this.fiscalPeriod = fiscalPeriod;
        this.glAccount = glAccount;
        this.capacity = capacity;
        this.invoiceRef = invoiceRef;
        this.budget = budget;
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

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getBudget() {
        return budget;
    }

    public FilingMetricStatus getStatus() {
        return status;
    }

    public void setStatus(FilingMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FilingMetricStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FilingMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netTotal() {
        return Math.round(weight * (double) capacity * 100.0) / 100.0;
    }

    public FilingMetric copy() {
        return new FilingMetric(
                code,
                name,
                weight,
                graceDays,
                externalRef,
                visible,
                fiscalPeriod,
                glAccount,
                capacity,
                invoiceRef,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

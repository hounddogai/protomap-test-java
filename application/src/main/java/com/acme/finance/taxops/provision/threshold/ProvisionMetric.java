package com.acme.finance.taxops.provision.threshold;

import com.acme.finance.kit.text.Text;

/** A provision metric as the provision team keeps it. */
public final class ProvisionMetric {
    private String code;
    private String label;
    private String name;
    private final double amount;
    private String fiscalPeriod;
    private ProvisionMetricStatus status;

    public ProvisionMetric(
            String code,
            String label,
            String name,
            double amount,
            String fiscalPeriod,
            ProvisionMetricStatus status) {
        this.code = code;
        this.label = label;
        this.name = name;
        this.amount = amount;
        this.fiscalPeriod = fiscalPeriod;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getAmount() {
        return amount;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public ProvisionMetricStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionMetricStatus status) {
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

    public boolean canMoveTo(ProvisionMetricStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == ProvisionMetricStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ProvisionMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "provision metric", code);
    }

    public double measuredValue() {
        return amount;
    }

    public ProvisionMetric copy() {
        return new ProvisionMetric(code, label, name, amount, fiscalPeriod, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

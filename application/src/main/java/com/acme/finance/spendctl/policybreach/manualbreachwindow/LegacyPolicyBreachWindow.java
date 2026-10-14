package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import com.acme.finance.kit.text.Text;

/** A legacy policy breach window. Its code is unique within a tenant. */
public final class LegacyPolicyBreachWindow {
    private String code;
    private String name;
    private final boolean active;
    private final double interestRate;
    private String label;
    private final int retries;
    private String fiscalPeriod;
    private LegacyPolicyBreachWindowStatus status;

    public LegacyPolicyBreachWindow(
            String code,
            String name,
            boolean active,
            double interestRate,
            String label,
            int retries,
            String fiscalPeriod,
            LegacyPolicyBreachWindowStatus status) {
        this.code = code;
        this.name = name;
        this.active = active;
        this.interestRate = interestRate;
        this.label = label;
        this.retries = retries;
        this.fiscalPeriod = fiscalPeriod;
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

    public boolean isActive() {
        return active;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getRetries() {
        return retries;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public LegacyPolicyBreachWindowStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyPolicyBreachWindowStatus status) {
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

    public boolean canMoveTo(LegacyPolicyBreachWindowStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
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

    public void moveTo(LegacyPolicyBreachWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy policy breach window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedVolume() {
        return Math.round((double) retries * interestRate * 100.0) / 100.0;
    }

    public LegacyPolicyBreachWindow copy() {
        return new LegacyPolicyBreachWindow(code, name, active, interestRate, label, retries, fiscalPeriod, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

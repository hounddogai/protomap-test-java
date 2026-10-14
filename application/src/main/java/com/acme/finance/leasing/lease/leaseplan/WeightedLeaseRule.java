package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.kit.text.Text;

/** A weighted lease rule as the lease team keeps it. */
public final class WeightedLeaseRule {
    private String code;
    private String label;
    private final double taxRate;
    private String glAccount;
    private int graceDays;
    private final double margin;
    private final String fiscalPeriod;
    private final double maximum;
    private final int retries;
    private final String locale;
    private WeightedLeaseRuleStatus status;

    public WeightedLeaseRule(
            String code,
            String label,
            double taxRate,
            String glAccount,
            int graceDays,
            double margin,
            String fiscalPeriod,
            double maximum,
            int retries,
            String locale,
            WeightedLeaseRuleStatus status) {
        this.code = code;
        this.label = label;
        this.taxRate = taxRate;
        this.glAccount = glAccount;
        this.graceDays = graceDays;
        this.margin = margin;
        this.fiscalPeriod = fiscalPeriod;
        this.maximum = maximum;
        this.retries = retries;
        this.locale = locale;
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

    public double getTaxRate() {
        return taxRate;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public double getMargin() {
        return margin;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getRetries() {
        return retries;
    }

    public String getLocale() {
        return locale;
    }

    public WeightedLeaseRuleStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedLeaseRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedLeaseRuleStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == WeightedLeaseRuleStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                return next == WeightedLeaseRuleStatus.IN_PROGRESS || next == WeightedLeaseRuleStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedLeaseRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted lease rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netTotal() {
        return Math.round((double) graceDays * (double) retries * 100.0) / 100.0;
    }

    public WeightedLeaseRule copy() {
        return new WeightedLeaseRule(
                code,
                label,
                taxRate,
                glAccount,
                graceDays,
                margin,
                fiscalPeriod,
                maximum,
                retries,
                locale,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}

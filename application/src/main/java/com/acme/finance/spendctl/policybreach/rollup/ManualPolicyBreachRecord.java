package com.acme.finance.spendctl.policybreach.rollup;

import com.acme.finance.kit.text.Text;

/** A manual policy breach record as the policy breach team keeps it. */
public final class ManualPolicyBreachRecord {
    private final String code;
    private String name;
    private final double taxRate;
    private final int limit;
    private String glAccount;
    private final int windowDays;
    private final String title;
    private final double principal;
    private final String timezone;
    private ManualPolicyBreachRecordStatus status;

    public ManualPolicyBreachRecord(
            String code,
            String name,
            double taxRate,
            int limit,
            String glAccount,
            int windowDays,
            String title,
            double principal,
            String timezone,
            ManualPolicyBreachRecordStatus status) {
        this.code = code;
        this.name = name;
        this.taxRate = taxRate;
        this.limit = limit;
        this.glAccount = glAccount;
        this.windowDays = windowDays;
        this.title = title;
        this.principal = principal;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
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

    public int getLimit() {
        return limit;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getTitle() {
        return title;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getTimezone() {
        return timezone;
    }

    public ManualPolicyBreachRecordStatus getStatus() {
        return status;
    }

    public void setStatus(ManualPolicyBreachRecordStatus status) {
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

    public boolean canMoveTo(ManualPolicyBreachRecordStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ManualPolicyBreachRecordStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == ManualPolicyBreachRecordStatus.REOPENED;
            }
            case REOPENED -> {
                return next == ManualPolicyBreachRecordStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ManualPolicyBreachRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual policy breach record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedTotal() {
        return Math.round((taxRate + (double) windowDays) * 100.0) / 100.0;
    }

    public ManualPolicyBreachRecord copy() {
        return new ManualPolicyBreachRecord(
                code,
                name,
                taxRate,
                limit,
                glAccount,
                windowDays,
                title,
                principal,
                timezone,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

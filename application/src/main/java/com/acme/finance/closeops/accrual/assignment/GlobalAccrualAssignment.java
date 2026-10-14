package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a global accrual assignment and its current status. */
public final class GlobalAccrualAssignment {
    private final String code;
    private final String title;
    private double rate;
    private final Map<String, String> attributes;
    private final double cost;
    private final String counterparty;
    private String glAccount;
    private double principal;
    private final String source;
    private final String phone;
    private GlobalAccrualAssignmentStatus status;

    public GlobalAccrualAssignment(
            String code,
            String title,
            double rate,
            Map<String, String> attributes,
            double cost,
            String counterparty,
            String glAccount,
            double principal,
            String source,
            String phone,
            GlobalAccrualAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.rate = rate;
        this.attributes = attributes;
        this.cost = cost;
        this.counterparty = counterparty;
        this.glAccount = glAccount;
        this.principal = principal;
        this.source = source;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getCost() {
        return cost;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public String getSource() {
        return source;
    }

    public String getPhone() {
        return phone;
    }

    public GlobalAccrualAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalAccrualAssignmentStatus status) {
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

    public boolean canMoveTo(GlobalAccrualAssignmentStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == GlobalAccrualAssignmentStatus.REOPENED;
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
                return next == GlobalAccrualAssignmentStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(GlobalAccrualAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global accrual assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "global accrual assignment", code);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double adjustedValue() {
        return Math.round((cost + principal) * 100.0) / 100.0;
    }

    public GlobalAccrualAssignment copy() {
        return new GlobalAccrualAssignment(
                code,
                title,
                rate,
                attributes,
                cost,
                counterparty,
                glAccount,
                principal,
                source,
                phone,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}

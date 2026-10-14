package com.acme.finance.cashmgmt.cashposition.rule;

import com.acme.finance.kit.text.Text;

/** A cash position audit as the cash position team keeps it. */
public final class CashPositionAudit {
    private String code;
    private String name;
    private double margin;
    private final String country;
    private final double score;
    private final boolean active;
    private String phone;
    private final int priority;
    private final double cost;
    private final String locale;
    private CashPositionAuditStatus status;

    public CashPositionAudit(
            String code,
            String name,
            double margin,
            String country,
            double score,
            boolean active,
            String phone,
            int priority,
            double cost,
            String locale,
            CashPositionAuditStatus status) {
        this.code = code;
        this.name = name;
        this.margin = margin;
        this.country = country;
        this.score = score;
        this.active = active;
        this.phone = phone;
        this.priority = priority;
        this.cost = cost;
        this.locale = locale;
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

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public String getCountry() {
        return country;
    }

    public double getScore() {
        return score;
    }

    public boolean isActive() {
        return active;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getPriority() {
        return priority;
    }

    public double getCost() {
        return cost;
    }

    public String getLocale() {
        return locale;
    }

    public CashPositionAuditStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionAuditStatus status) {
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

    public boolean canMoveTo(CashPositionAuditStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(CashPositionAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "cash position audit", code);
    }

    public double adjustedLoad() {
        return Math.round(cost * score * 100.0) / 100.0;
    }

    public CashPositionAudit copy() {
        return new CashPositionAudit(code, name, margin, country, score, active, phone, priority, cost, locale, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}

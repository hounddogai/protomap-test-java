package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.text.Text;

/** A policy breach notice. Its code is unique within a tenant. */
public final class PolicyBreachNotice {
    private final String code;
    private final String title;
    private final String description;
    private final String ownerId;
    private final int retries;
    private final int valueDate;
    private PolicyBreachNoticeStatus status;

    public PolicyBreachNotice(
            String code,
            String title,
            String description,
            String ownerId,
            int retries,
            int valueDate,
            PolicyBreachNoticeStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.ownerId = ownerId;
        this.retries = retries;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getRetries() {
        return retries;
    }

    public int getValueDate() {
        return valueDate;
    }

    public PolicyBreachNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachNoticeStatus status) {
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

    public boolean canMoveTo(PolicyBreachNoticeStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PolicyBreachNoticeStatus.APPROVED || next == PolicyBreachNoticeStatus.REJECTED;
            }
            case APPROVED -> {
                return next == PolicyBreachNoticeStatus.REJECTED;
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

    public void moveTo(PolicyBreachNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedExposure() {
        return Math.round(((double) retries + (double) valueDate) * 100.0) / 100.0;
    }

    public PolicyBreachNotice copy() {
        return new PolicyBreachNotice(code, title, description, ownerId, retries, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

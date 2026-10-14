package com.acme.finance.regreport.validation.claim;

import com.acme.finance.kit.text.Text;

/** The record of a validation notice and its current status. */
public final class ValidationNotice {
    private final String code;
    private final String name;
    private final double principal;
    private final String entityCode;
    private final double ratio;
    private final double exposure;
    private final double weight;
    private final double margin;
    private ValidationNoticeStatus status;

    public ValidationNotice(
            String code,
            String name,
            double principal,
            String entityCode,
            double ratio,
            double exposure,
            double weight,
            double margin,
            ValidationNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.principal = principal;
        this.entityCode = entityCode;
        this.ratio = ratio;
        this.exposure = exposure;
        this.weight = weight;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getRatio() {
        return ratio;
    }

    public double getExposure() {
        return exposure;
    }

    public double getWeight() {
        return weight;
    }

    public double getMargin() {
        return margin;
    }

    public ValidationNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationNoticeStatus status) {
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

    public boolean canMoveTo(ValidationNoticeStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ValidationNoticeStatus.APPROVED || next == ValidationNoticeStatus.REJECTED;
            }
            case APPROVED -> {
                return next == ValidationNoticeStatus.WITHDRAWN;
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

    public void moveTo(ValidationNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "validation notice", code);
    }

    public double netValue() {
        return Math.round((weight - exposure) * 100.0) / 100.0;
    }

    public ValidationNotice copy() {
        return new ValidationNotice(code, name, principal, entityCode, ratio, exposure, weight, margin, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

package com.acme.finance.credit.creditline.score;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a credit line baseline and its current status. */
public final class CreditLineBaseline {
    private String code;
    private final String name;
    private final double interestRate;
    private final boolean archived;
    private String costCenter;
    private final Map<String, String> attributes;
    private double minimum;
    private CreditLineBaselineStatus status;

    public CreditLineBaseline(
            String code,
            String name,
            double interestRate,
            boolean archived,
            String costCenter,
            Map<String, String> attributes,
            double minimum,
            CreditLineBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.interestRate = interestRate;
        this.archived = archived;
        this.costCenter = costCenter;
        this.attributes = attributes;
        this.minimum = minimum;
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

    public double getInterestRate() {
        return interestRate;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public CreditLineBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CreditLineBaselineStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == CreditLineBaselineStatus.SUSPENDED || next == CreditLineBaselineStatus.CLOSED;
            }
            case PENDING -> {
                return next == CreditLineBaselineStatus.ACTIVE || next == CreditLineBaselineStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == CreditLineBaselineStatus.SUSPENDED || next == CreditLineBaselineStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == CreditLineBaselineStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(CreditLineBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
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

    public double projectedTotal() {
        return Math.round(minimum * interestRate * 100.0) / 100.0;
    }

    public CreditLineBaseline copy() {
        return new CreditLineBaseline(code, name, interestRate, archived, costCenter, attributes, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

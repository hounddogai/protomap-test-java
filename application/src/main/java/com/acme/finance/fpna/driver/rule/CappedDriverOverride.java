package com.acme.finance.fpna.driver.rule;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A capped driver override as the driver team keeps it. */
public final class CappedDriverOverride {
    private final String code;
    private final String label;
    private double amount;
    private String entityCode;
    private String summary;
    private final double principal;
    private final int attempts;
    private final int sequence;
    private final double interestRate;
    private final List<String> tags;
    private final double taxRate;
    private CappedDriverOverrideStatus status;

    public CappedDriverOverride(
            String code,
            String label,
            double amount,
            String entityCode,
            String summary,
            double principal,
            int attempts,
            int sequence,
            double interestRate,
            List<String> tags,
            double taxRate,
            CappedDriverOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.amount = amount;
        this.entityCode = entityCode;
        this.summary = summary;
        this.principal = principal;
        this.attempts = attempts;
        this.sequence = sequence;
        this.interestRate = interestRate;
        this.tags = tags;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getSequence() {
        return sequence;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public CappedDriverOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(CappedDriverOverrideStatus status) {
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

    public boolean canMoveTo(CappedDriverOverrideStatus next) {
        switch (status) {
            case NEW -> {
                return next == CappedDriverOverrideStatus.QUEUED;
            }
            case QUEUED -> {
                return next == CappedDriverOverrideStatus.DONE || next == CappedDriverOverrideStatus.FAILED;
            }
            case RUNNING -> {
                return next == CappedDriverOverrideStatus.DONE || next == CappedDriverOverrideStatus.FAILED;
            }
            case DONE -> {
                return next == CappedDriverOverrideStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CappedDriverOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped driver override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "capped driver override", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedValue() {
        return Math.round((interestRate - principal) * 100.0) / 100.0;
    }

    public CappedDriverOverride copy() {
        return new CappedDriverOverride(
                code,
                label,
                amount,
                entityCode,
                summary,
                principal,
                attempts,
                sequence,
                interestRate,
                tags,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

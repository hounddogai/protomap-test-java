package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One accrual rule, with what the planners need to act on it. */
public final class AccrualRule {
    private String code;
    private final String name;
    private int durationMinutes;
    private String ledgerCode;
    private double rate;
    private final List<String> tags;
    private AccrualRuleStatus status;

    public AccrualRule(
            String code,
            String name,
            int durationMinutes,
            String ledgerCode,
            double rate,
            List<String> tags,
            AccrualRuleStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.ledgerCode = ledgerCode;
        this.rate = rate;
        this.tags = tags;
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

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public List<String> getTags() {
        return tags;
    }

    public AccrualRuleStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualRuleStatus status) {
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

    public boolean canMoveTo(AccrualRuleStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == AccrualRuleStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == AccrualRuleStatus.CANCELLED;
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

    public void moveTo(AccrualRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedLoad() {
        return Math.round((double) durationMinutes * rate * 100.0) / 100.0;
    }

    public AccrualRule copy() {
        return new AccrualRule(code, name, durationMinutes, ledgerCode, rate, tags, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

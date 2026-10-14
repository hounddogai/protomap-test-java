package com.acme.finance.cashmgmt.liquidity.mapping;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A capped liquidity agreement. Its code is unique within a tenant. */
public final class CappedLiquidityAgreement {
    private String code;
    private String name;
    private String reviewer;
    private final double maximum;
    private final List<String> tags;
    private double budget;
    private final int attempts;
    private final String glAccount;
    private CappedLiquidityAgreementStatus status;

    public CappedLiquidityAgreement(
            String code,
            String name,
            String reviewer,
            double maximum,
            List<String> tags,
            double budget,
            int attempts,
            String glAccount,
            CappedLiquidityAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.reviewer = reviewer;
        this.maximum = maximum;
        this.tags = tags;
        this.budget = budget;
        this.attempts = attempts;
        this.glAccount = glAccount;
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

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public double getMaximum() {
        return maximum;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public CappedLiquidityAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(CappedLiquidityAgreementStatus status) {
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

    public boolean canMoveTo(CappedLiquidityAgreementStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == CappedLiquidityAgreementStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CappedLiquidityAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped liquidity agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedLoad() {
        return Math.round((budget - maximum) * 100.0) / 100.0;
    }

    public CappedLiquidityAgreement copy() {
        return new CappedLiquidityAgreement(code, name, reviewer, maximum, tags, budget, attempts, glAccount, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

package com.acme.finance.spendctl.spendlimit.preference;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A spend limit review. Its code is unique within a tenant. */
public final class SpendLimitReview {
    private final String code;
    private final String label;
    private final double amount;
    private final double cost;
    private final List<String> tags;
    private final String ledgerCode;
    private final double weight;
    private final double budget;
    private SpendLimitReviewStatus status;

    public SpendLimitReview(
            String code,
            String label,
            double amount,
            double cost,
            List<String> tags,
            String ledgerCode,
            double weight,
            double budget,
            SpendLimitReviewStatus status) {
        this.code = code;
        this.label = label;
        this.amount = amount;
        this.cost = cost;
        this.tags = tags;
        this.ledgerCode = ledgerCode;
        this.weight = weight;
        this.budget = budget;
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

    public double getCost() {
        return cost;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getWeight() {
        return weight;
    }

    public double getBudget() {
        return budget;
    }

    public SpendLimitReviewStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitReviewStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SpendLimitReviewStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedExposure() {
        return Math.round((amount + weight) * 100.0) / 100.0;
    }

    public SpendLimitReview copy() {
        return new SpendLimitReview(code, label, amount, cost, tags, ledgerCode, weight, budget, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

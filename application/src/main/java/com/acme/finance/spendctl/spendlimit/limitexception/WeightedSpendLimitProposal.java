package com.acme.finance.spendctl.spendlimit.limitexception;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a weighted spend limit proposal and its current status. */
public final class WeightedSpendLimitProposal {
    private final String code;
    private final String title;
    private final double weight;
    private final List<String> tags;
    private final String ledgerCode;
    private final String counterparty;
    private final String currency;
    private final String source;
    private final int durationMinutes;
    private final double minimum;
    private WeightedSpendLimitProposalStatus status;

    public WeightedSpendLimitProposal(
            String code,
            String title,
            double weight,
            List<String> tags,
            String ledgerCode,
            String counterparty,
            String currency,
            String source,
            int durationMinutes,
            double minimum,
            WeightedSpendLimitProposalStatus status) {
        this.code = code;
        this.title = title;
        this.weight = weight;
        this.tags = tags;
        this.ledgerCode = ledgerCode;
        this.counterparty = counterparty;
        this.currency = currency;
        this.source = source;
        this.durationMinutes = durationMinutes;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getWeight() {
        return weight;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getCurrency() {
        return currency;
    }

    public String getSource() {
        return source;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getMinimum() {
        return minimum;
    }

    public WeightedSpendLimitProposalStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedSpendLimitProposalStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedSpendLimitProposalStatus next) {
        switch (status) {
            case IDLE -> {
                return next == WeightedSpendLimitProposalStatus.WARMING;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == WeightedSpendLimitProposalStatus.DRAINING;
            }
            case DRAINING -> {
                return next == WeightedSpendLimitProposalStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(WeightedSpendLimitProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted spend limit proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedValue() {
        return Math.round((minimum - weight) * 100.0) / 100.0;
    }

    public WeightedSpendLimitProposal copy() {
        return new WeightedSpendLimitProposal(
                code,
                title,
                weight,
                tags,
                ledgerCode,
                counterparty,
                currency,
                source,
                durationMinutes,
                minimum,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}

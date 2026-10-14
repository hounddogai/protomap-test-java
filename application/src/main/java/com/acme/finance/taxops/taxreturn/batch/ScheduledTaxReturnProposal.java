package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A scheduled tax return proposal as the tax return team keeps it. */
public final class ScheduledTaxReturnProposal {
    private final String code;
    private final String title;
    private final String counterparty;
    private final double maximum;
    private final int batchSize;
    private final List<String> tags;
    private final double amount;
    private ScheduledTaxReturnProposalStatus status;

    public ScheduledTaxReturnProposal(
            String code,
            String title,
            String counterparty,
            double maximum,
            int batchSize,
            List<String> tags,
            double amount,
            ScheduledTaxReturnProposalStatus status) {
        this.code = code;
        this.title = title;
        this.counterparty = counterparty;
        this.maximum = maximum;
        this.batchSize = batchSize;
        this.tags = tags;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getAmount() {
        return amount;
    }

    public ScheduledTaxReturnProposalStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledTaxReturnProposalStatus status) {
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

    public boolean canMoveTo(ScheduledTaxReturnProposalStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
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

    public void moveTo(ScheduledTaxReturnProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled tax return proposal %s cannot move from %s to %s", code, status, next));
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

    public double adjustedExposure() {
        return Math.round(((double) batchSize - maximum) * 100.0) / 100.0;
    }

    public ScheduledTaxReturnProposal copy() {
        return new ScheduledTaxReturnProposal(code, title, counterparty, maximum, batchSize, tags, amount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

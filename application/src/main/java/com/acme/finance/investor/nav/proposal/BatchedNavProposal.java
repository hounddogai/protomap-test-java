package com.acme.finance.investor.nav.proposal;

import com.acme.finance.kit.text.Text;

/** A batched nav proposal. Its code is unique within a tenant. */
public final class BatchedNavProposal {
    private final String code;
    private final String title;
    private final int retries;
    private final double score;
    private final double taxRate;
    private final String source;
    private final String region;
    private final double interestRate;
    private final int batchSize;
    private final String label;
    private final int priority;
    private BatchedNavProposalStatus status;

    public BatchedNavProposal(
            String code,
            String title,
            int retries,
            double score,
            double taxRate,
            String source,
            String region,
            double interestRate,
            int batchSize,
            String label,
            int priority,
            BatchedNavProposalStatus status) {
        this.code = code;
        this.title = title;
        this.retries = retries;
        this.score = score;
        this.taxRate = taxRate;
        this.source = source;
        this.region = region;
        this.interestRate = interestRate;
        this.batchSize = batchSize;
        this.label = label;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getRetries() {
        return retries;
    }

    public double getScore() {
        return score;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getSource() {
        return source;
    }

    public String getRegion() {
        return region;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getLabel() {
        return label;
    }

    public int getPriority() {
        return priority;
    }

    public BatchedNavProposalStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedNavProposalStatus status) {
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

    public boolean canMoveTo(BatchedNavProposalStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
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

    public void moveTo(BatchedNavProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched nav proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedTotal() {
        return Math.round((score - taxRate) * 100.0) / 100.0;
    }

    public BatchedNavProposal copy() {
        return new BatchedNavProposal(
                code,
                title,
                retries,
                score,
                taxRate,
                source,
                region,
                interestRate,
                batchSize,
                label,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}

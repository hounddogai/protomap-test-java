package com.acme.finance.fpna.variance.metric;

import com.acme.finance.kit.text.Text;

/** A variance entry. Its code is unique within a tenant. */
public final class VarianceEntry {
    private final String code;
    private String name;
    private final int limit;
    private int revision;
    private String source;
    private final double rate;
    private final String ledgerCode;
    private final int attempts;
    private final String reviewer;
    private VarianceEntryStatus status;

    public VarianceEntry(
            String code,
            String name,
            int limit,
            int revision,
            String source,
            double rate,
            String ledgerCode,
            int attempts,
            String reviewer,
            VarianceEntryStatus status) {
        this.code = code;
        this.name = name;
        this.limit = limit;
        this.revision = revision;
        this.source = source;
        this.rate = rate;
        this.ledgerCode = ledgerCode;
        this.attempts = attempts;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getLimit() {
        return limit;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public double getRate() {
        return rate;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getReviewer() {
        return reviewer;
    }

    public VarianceEntryStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceEntryStatus status) {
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

    public boolean canMoveTo(VarianceEntryStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(VarianceEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedExposure() {
        return Math.round(((double) attempts - rate) * 100.0) / 100.0;
    }

    public VarianceEntry copy() {
        return new VarianceEntry(code, name, limit, revision, source, rate, ledgerCode, attempts, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}

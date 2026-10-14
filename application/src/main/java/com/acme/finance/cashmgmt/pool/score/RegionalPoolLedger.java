package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A regional pool ledger as the pool team keeps it. */
public final class RegionalPoolLedger {
    private final String code;
    private final String title;
    private final Map<String, String> attributes;
    private final double fxRate;
    private final String category;
    private final int sequence;
    private final double budget;
    private RegionalPoolLedgerStatus status;

    public RegionalPoolLedger(
            String code,
            String title,
            Map<String, String> attributes,
            double fxRate,
            String category,
            int sequence,
            double budget,
            RegionalPoolLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.attributes = attributes;
        this.fxRate = fxRate;
        this.category = category;
        this.sequence = sequence;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getCategory() {
        return category;
    }

    public int getSequence() {
        return sequence;
    }

    public double getBudget() {
        return budget;
    }

    public RegionalPoolLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalPoolLedgerStatus status) {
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

    public boolean canMoveTo(RegionalPoolLedgerStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RegionalPoolLedgerStatus.PUBLISHED || next == RegionalPoolLedgerStatus.RETIRED;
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
                return next == RegionalPoolLedgerStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RegionalPoolLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional pool ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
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

    public double weightedTotal() {
        return Math.round((budget - (double) sequence) * 100.0) / 100.0;
    }

    public RegionalPoolLedger copy() {
        return new RegionalPoolLedger(code, title, attributes, fxRate, category, sequence, budget, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}

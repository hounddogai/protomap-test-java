package com.acme.finance.taxops.taxlot.lotplan;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a tax lot score and its current status. */
public final class TaxLotScore {
    private final String code;
    private final String label;
    private final List<String> tags;
    private final double interestRate;
    private int startsAt;
    private final int createdAt;
    private final double maximum;
    private final String counterparty;
    private final double ceiling;
    private TaxLotScoreStatus status;

    public TaxLotScore(
            String code,
            String label,
            List<String> tags,
            double interestRate,
            int startsAt,
            int createdAt,
            double maximum,
            String counterparty,
            double ceiling,
            TaxLotScoreStatus status) {
        this.code = code;
        this.label = label;
        this.tags = tags;
        this.interestRate = interestRate;
        this.startsAt = startsAt;
        this.createdAt = createdAt;
        this.maximum = maximum;
        this.counterparty = counterparty;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getCeiling() {
        return ceiling;
    }

    public TaxLotScoreStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotScoreStatus status) {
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

    public boolean canMoveTo(TaxLotScoreStatus next) {
        switch (status) {
            case IDLE -> {
                return next == TaxLotScoreStatus.READY;
            }
            case WARMING -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == TaxLotScoreStatus.DRAINING || next == TaxLotScoreStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxLotScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedVolume() {
        return Math.round(((double) createdAt + (double) startsAt) * 100.0) / 100.0;
    }

    public TaxLotScore copy() {
        return new TaxLotScore(
                code,
                label,
                tags,
                interestRate,
                startsAt,
                createdAt,
                maximum,
                counterparty,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

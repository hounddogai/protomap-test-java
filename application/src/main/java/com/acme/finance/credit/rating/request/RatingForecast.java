package com.acme.finance.credit.rating.request;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a rating forecast and its current status. */
public final class RatingForecast {
    private String code;
    private final String label;
    private final int batchSize;
    private final String counterparty;
    private String fiscalPeriod;
    private int startsAt;
    private final String timezone;
    private final boolean pinned;
    private final String ledgerCode;
    private final List<String> tags;
    private RatingForecastStatus status;

    public RatingForecast(
            String code,
            String label,
            int batchSize,
            String counterparty,
            String fiscalPeriod,
            int startsAt,
            String timezone,
            boolean pinned,
            String ledgerCode,
            List<String> tags,
            RatingForecastStatus status) {
        this.code = code;
        this.label = label;
        this.batchSize = batchSize;
        this.counterparty = counterparty;
        this.fiscalPeriod = fiscalPeriod;
        this.startsAt = startsAt;
        this.timezone = timezone;
        this.pinned = pinned;
        this.ledgerCode = ledgerCode;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getTimezone() {
        return timezone;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public List<String> getTags() {
        return tags;
    }

    public RatingForecastStatus getStatus() {
        return status;
    }

    public void setStatus(RatingForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RatingForecastStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == RatingForecastStatus.REVOKED || next == RatingForecastStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == RatingForecastStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(RatingForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netVolume() {
        return Math.round((double) startsAt * (double) batchSize * 100.0) / 100.0;
    }

    public RatingForecast copy() {
        return new RatingForecast(
                code,
                label,
                batchSize,
                counterparty,
                fiscalPeriod,
                startsAt,
                timezone,
                pinned,
                ledgerCode,
                tags,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

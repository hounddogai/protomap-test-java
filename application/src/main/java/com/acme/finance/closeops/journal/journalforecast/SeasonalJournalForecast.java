package com.acme.finance.closeops.journal.journalforecast;

import com.acme.finance.kit.text.Text;

/** A seasonal journal forecast. Its code is unique within a tenant. */
public final class SeasonalJournalForecast {
    private final String code;
    private String label;
    private final double discount;
    private int updatedAt;
    private final double interestRate;
    private final String summary;
    private final double budget;
    private final double margin;
    private String entityCode;
    private SeasonalJournalForecastStatus status;

    public SeasonalJournalForecast(
            String code,
            String label,
            double discount,
            int updatedAt,
            double interestRate,
            String summary,
            double budget,
            double margin,
            String entityCode,
            SeasonalJournalForecastStatus status) {
        this.code = code;
        this.label = label;
        this.discount = discount;
        this.updatedAt = updatedAt;
        this.interestRate = interestRate;
        this.summary = summary;
        this.budget = budget;
        this.margin = margin;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getDiscount() {
        return discount;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getSummary() {
        return summary;
    }

    public double getBudget() {
        return budget;
    }

    public double getMargin() {
        return margin;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public SeasonalJournalForecastStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalJournalForecastStatus status) {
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

    public boolean canMoveTo(SeasonalJournalForecastStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == SeasonalJournalForecastStatus.GRANTED || next == SeasonalJournalForecastStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == SeasonalJournalForecastStatus.REVOKED || next == SeasonalJournalForecastStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == SeasonalJournalForecastStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalJournalForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal journal forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "seasonal journal forecast", code);
    }

    public double netVolume() {
        return Math.round((budget + discount) * 100.0) / 100.0;
    }

    public SeasonalJournalForecast copy() {
        return new SeasonalJournalForecast(
                code,
                label,
                discount,
                updatedAt,
                interestRate,
                summary,
                budget,
                margin,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

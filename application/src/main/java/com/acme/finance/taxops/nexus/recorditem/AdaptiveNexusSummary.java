package com.acme.finance.taxops.nexus.recorditem;

import com.acme.finance.kit.text.Text;

/** A adaptive nexus summary. Its code is unique within a tenant. */
public final class AdaptiveNexusSummary {
    private final String code;
    private String title;
    private double weight;
    private final String fiscalPeriod;
    private int revision;
    private String currency;
    private int version;
    private final int valueDate;
    private final double interestRate;
    private final String category;
    private AdaptiveNexusSummaryStatus status;

    public AdaptiveNexusSummary(
            String code,
            String title,
            double weight,
            String fiscalPeriod,
            int revision,
            String currency,
            int version,
            int valueDate,
            double interestRate,
            String category,
            AdaptiveNexusSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.weight = weight;
        this.fiscalPeriod = fiscalPeriod;
        this.revision = revision;
        this.currency = currency;
        this.version = version;
        this.valueDate = valueDate;
        this.interestRate = interestRate;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getCategory() {
        return category;
    }

    public AdaptiveNexusSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveNexusSummaryStatus status) {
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

    public boolean canMoveTo(AdaptiveNexusSummaryStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == AdaptiveNexusSummaryStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == AdaptiveNexusSummaryStatus.REVOKED;
            }
            case REVOKED -> {
                return next == AdaptiveNexusSummaryStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveNexusSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive nexus summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "adaptive nexus summary", code);
    }

    public double adjustedLoad() {
        return Math.round((weight + (double) revision) * 100.0) / 100.0;
    }

    public AdaptiveNexusSummary copy() {
        return new AdaptiveNexusSummary(
                code,
                title,
                weight,
                fiscalPeriod,
                revision,
                currency,
                version,
                valueDate,
                interestRate,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}

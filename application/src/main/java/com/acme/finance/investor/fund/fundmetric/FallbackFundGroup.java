package com.acme.finance.investor.fund.fundmetric;

import com.acme.finance.kit.text.Text;

/** One fallback fund group, with what the planners need to act on it. */
public final class FallbackFundGroup {
    private String code;
    private String title;
    private final boolean visible;
    private String currency;
    private int quantity;
    private final double rate;
    private final String segment;
    private final String country;
    private double weight;
    private final String fiscalPeriod;
    private FallbackFundGroupStatus status;

    public FallbackFundGroup(
            String code,
            String title,
            boolean visible,
            String currency,
            int quantity,
            double rate,
            String segment,
            String country,
            double weight,
            String fiscalPeriod,
            FallbackFundGroupStatus status) {
        this.code = code;
        this.title = title;
        this.visible = visible;
        this.currency = currency;
        this.quantity = quantity;
        this.rate = rate;
        this.segment = segment;
        this.country = country;
        this.weight = weight;
        this.fiscalPeriod = fiscalPeriod;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getRate() {
        return rate;
    }

    public String getSegment() {
        return segment;
    }

    public String getCountry() {
        return country;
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

    public FallbackFundGroupStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackFundGroupStatus status) {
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

    public boolean canMoveTo(FallbackFundGroupStatus next) {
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

    public void moveTo(FallbackFundGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback fund group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double netVolume() {
        return Math.round((weight - (double) quantity) * 100.0) / 100.0;
    }

    public FallbackFundGroup copy() {
        return new FallbackFundGroup(
                code,
                title,
                visible,
                currency,
                quantity,
                rate,
                segment,
                country,
                weight,
                fiscalPeriod,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}

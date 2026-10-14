package com.acme.finance.revrec.standaloneprice.target;

import com.acme.finance.kit.text.Text;

/** A standalone price mapping. Its code is unique within a tenant. */
public final class StandalonePriceMapping {
    private String code;
    private final String title;
    private final double threshold;
    private String country;
    private final double score;
    private String source;
    private final int valueDate;
    private final String glAccount;
    private final String channel;
    private StandalonePriceMappingStatus status;

    public StandalonePriceMapping(
            String code,
            String title,
            double threshold,
            String country,
            double score,
            String source,
            int valueDate,
            String glAccount,
            String channel,
            StandalonePriceMappingStatus status) {
        this.code = code;
        this.title = title;
        this.threshold = threshold;
        this.country = country;
        this.score = score;
        this.source = source;
        this.valueDate = valueDate;
        this.glAccount = glAccount;
        this.channel = channel;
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

    public double getThreshold() {
        return threshold;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getScore() {
        return score;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getChannel() {
        return channel;
    }

    public StandalonePriceMappingStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceMappingStatus status) {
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

    public boolean canMoveTo(StandalonePriceMappingStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == StandalonePriceMappingStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedLoad() {
        return Math.round((score + threshold) * 100.0) / 100.0;
    }

    public StandalonePriceMapping copy() {
        return new StandalonePriceMapping(
                code,
                title,
                threshold,
                country,
                score,
                source,
                valueDate,
                glAccount,
                channel,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}

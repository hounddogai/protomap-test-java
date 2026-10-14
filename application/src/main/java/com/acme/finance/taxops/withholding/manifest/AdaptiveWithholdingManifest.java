package com.acme.finance.taxops.withholding.manifest;

import com.acme.finance.kit.text.Text;

/** A adaptive withholding manifest. Its code is unique within a tenant. */
public final class AdaptiveWithholdingManifest {
    private String code;
    private String title;
    private final String counterparty;
    private double score;
    private int endsAt;
    private double rate;
    private final int tenorDays;
    private String country;
    private final double ceiling;
    private AdaptiveWithholdingManifestStatus status;

    public AdaptiveWithholdingManifest(
            String code,
            String title,
            String counterparty,
            double score,
            int endsAt,
            double rate,
            int tenorDays,
            String country,
            double ceiling,
            AdaptiveWithholdingManifestStatus status) {
        this.code = code;
        this.title = title;
        this.counterparty = counterparty;
        this.score = score;
        this.endsAt = endsAt;
        this.rate = rate;
        this.tenorDays = tenorDays;
        this.country = country;
        this.ceiling = ceiling;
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

    public String getCounterparty() {
        return counterparty;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getCeiling() {
        return ceiling;
    }

    public AdaptiveWithholdingManifestStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveWithholdingManifestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveWithholdingManifestStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveWithholdingManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive withholding manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedLoad() {
        return Math.round((score + (double) tenorDays) * 100.0) / 100.0;
    }

    public AdaptiveWithholdingManifest copy() {
        return new AdaptiveWithholdingManifest(
                code,
                title,
                counterparty,
                score,
                endsAt,
                rate,
                tenorDays,
                country,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}

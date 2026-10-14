package com.acme.finance.regreport.template.exception;

import com.acme.finance.kit.text.Text;

/** The record of a regional template digest and its current status. */
public final class RegionalTemplateDigest {
    private String code;
    private final String title;
    private String region;
    private String name;
    private final int tenorDays;
    private final double principal;
    private final int attempts;
    private final String category;
    private final int durationMinutes;
    private final int limit;
    private final double score;
    private RegionalTemplateDigestStatus status;

    public RegionalTemplateDigest(
            String code,
            String title,
            String region,
            String name,
            int tenorDays,
            double principal,
            int attempts,
            String category,
            int durationMinutes,
            int limit,
            double score,
            RegionalTemplateDigestStatus status) {
        this.code = code;
        this.title = title;
        this.region = region;
        this.name = name;
        this.tenorDays = tenorDays;
        this.principal = principal;
        this.attempts = attempts;
        this.category = category;
        this.durationMinutes = durationMinutes;
        this.limit = limit;
        this.score = score;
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

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getCategory() {
        return category;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getLimit() {
        return limit;
    }

    public double getScore() {
        return score;
    }

    public RegionalTemplateDigestStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalTemplateDigestStatus status) {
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

    public boolean canMoveTo(RegionalTemplateDigestStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == RegionalTemplateDigestStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(RegionalTemplateDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional template digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "regional template digest", code);
    }

    public double weightedTotal() {
        return Math.round((principal + (double) limit) * 100.0) / 100.0;
    }

    public RegionalTemplateDigest copy() {
        return new RegionalTemplateDigest(
                code,
                title,
                region,
                name,
                tenorDays,
                principal,
                attempts,
                category,
                durationMinutes,
                limit,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}

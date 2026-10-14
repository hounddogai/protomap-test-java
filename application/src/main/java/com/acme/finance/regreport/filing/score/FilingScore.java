package com.acme.finance.regreport.filing.score;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a filing score and its current status. */
public final class FilingScore {
    private final String code;
    private String title;
    private final String timezone;
    private final Map<String, String> attributes;
    private String fiscalPeriod;
    private final boolean archived;
    private int updatedAt;
    private int revision;
    private int graceDays;
    private final int batchSize;
    private final int limit;
    private FilingScoreStatus status;

    public FilingScore(
            String code,
            String title,
            String timezone,
            Map<String, String> attributes,
            String fiscalPeriod,
            boolean archived,
            int updatedAt,
            int revision,
            int graceDays,
            int batchSize,
            int limit,
            FilingScoreStatus status) {
        this.code = code;
        this.title = title;
        this.timezone = timezone;
        this.attributes = attributes;
        this.fiscalPeriod = fiscalPeriod;
        this.archived = archived;
        this.updatedAt = updatedAt;
        this.revision = revision;
        this.graceDays = graceDays;
        this.batchSize = batchSize;
        this.limit = limit;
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

    public String getTimezone() {
        return timezone;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getLimit() {
        return limit;
    }

    public FilingScoreStatus getStatus() {
        return status;
    }

    public void setStatus(FilingScoreStatus status) {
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

    public boolean canMoveTo(FilingScoreStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FilingScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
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

    public double effectiveVolume() {
        return Math.round((double) graceDays * (double) updatedAt * 100.0) / 100.0;
    }

    public FilingScore copy() {
        return new FilingScore(
                code,
                title,
                timezone,
                attributes,
                fiscalPeriod,
                archived,
                updatedAt,
                revision,
                graceDays,
                batchSize,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

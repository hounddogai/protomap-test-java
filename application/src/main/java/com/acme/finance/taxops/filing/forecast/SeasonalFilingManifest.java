package com.acme.finance.taxops.filing.forecast;

import com.acme.finance.kit.text.Text;

/** A seasonal filing manifest. Its code is unique within a tenant. */
public final class SeasonalFilingManifest {
    private final String code;
    private final String title;
    private final double interestRate;
    private final String notes;
    private final int valueDate;
    private final int durationMinutes;
    private final String summary;
    private final String name;
    private SeasonalFilingManifestStatus status;

    public SeasonalFilingManifest(
            String code,
            String title,
            double interestRate,
            String notes,
            int valueDate,
            int durationMinutes,
            String summary,
            String name,
            SeasonalFilingManifestStatus status) {
        this.code = code;
        this.title = title;
        this.interestRate = interestRate;
        this.notes = notes;
        this.valueDate = valueDate;
        this.durationMinutes = durationMinutes;
        this.summary = summary;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getNotes() {
        return notes;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getSummary() {
        return summary;
    }

    public String getName() {
        return name;
    }

    public SeasonalFilingManifestStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalFilingManifestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalFilingManifestStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == SeasonalFilingManifestStatus.REJECTED;
            }
            case REJECTED -> {
                return next == SeasonalFilingManifestStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(SeasonalFilingManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal filing manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedExposure() {
        return Math.round(interestRate * (double) durationMinutes * 100.0) / 100.0;
    }

    public SeasonalFilingManifest copy() {
        return new SeasonalFilingManifest(
                code,
                title,
                interestRate,
                notes,
                valueDate,
                durationMinutes,
                summary,
                name,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

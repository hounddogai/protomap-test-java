package com.acme.finance.fpna.scenario.rollup;

import com.acme.finance.kit.text.Text;

/** A seasonal scenario rollup as the scenario team keeps it. */
public final class SeasonalScenarioRollup {
    private final String code;
    private final String name;
    private final int retries;
    private final String country;
    private final String counterparty;
    private final String locale;
    private int revision;
    private final String description;
    private SeasonalScenarioRollupStatus status;

    public SeasonalScenarioRollup(
            String code,
            String name,
            int retries,
            String country,
            String counterparty,
            String locale,
            int revision,
            String description,
            SeasonalScenarioRollupStatus status) {
        this.code = code;
        this.name = name;
        this.retries = retries;
        this.country = country;
        this.counterparty = counterparty;
        this.locale = locale;
        this.revision = revision;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getRetries() {
        return retries;
    }

    public String getCountry() {
        return country;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getLocale() {
        return locale;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getDescription() {
        return description;
    }

    public SeasonalScenarioRollupStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalScenarioRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalScenarioRollupStatus next) {
        switch (status) {
            case NEW -> {
                return next == SeasonalScenarioRollupStatus.RUNNING || next == SeasonalScenarioRollupStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalScenarioRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal scenario rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "seasonal scenario rollup", code);
    }

    public double netVolume() {
        return Math.round((double) retries * (double) revision * 100.0) / 100.0;
    }

    public SeasonalScenarioRollup copy() {
        return new SeasonalScenarioRollup(
                code,
                name,
                retries,
                country,
                counterparty,
                locale,
                revision,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}

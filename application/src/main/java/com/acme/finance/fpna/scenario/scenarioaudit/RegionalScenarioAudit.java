package com.acme.finance.fpna.scenario.scenarioaudit;

import com.acme.finance.kit.text.Text;

/** A regional scenario audit. Its code is unique within a tenant. */
public final class RegionalScenarioAudit {
    private final String code;
    private String name;
    private final String country;
    private final String ownerId;
    private final boolean pinned;
    private final String externalRef;
    private final String currency;
    private final String summary;
    private final double score;
    private RegionalScenarioAuditStatus status;

    public RegionalScenarioAudit(
            String code,
            String name,
            String country,
            String ownerId,
            boolean pinned,
            String externalRef,
            String currency,
            String summary,
            double score,
            RegionalScenarioAuditStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.ownerId = ownerId;
        this.pinned = pinned;
        this.externalRef = externalRef;
        this.currency = currency;
        this.summary = summary;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getCurrency() {
        return currency;
    }

    public String getSummary() {
        return summary;
    }

    public double getScore() {
        return score;
    }

    public RegionalScenarioAuditStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalScenarioAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalScenarioAuditStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == RegionalScenarioAuditStatus.DRAINING;
            }
            case READY -> {
                return next == RegionalScenarioAuditStatus.DRAINING || next == RegionalScenarioAuditStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RegionalScenarioAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional scenario audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return score;
    }

    public RegionalScenarioAudit copy() {
        return new RegionalScenarioAudit(
                code,
                name,
                country,
                ownerId,
                pinned,
                externalRef,
                currency,
                summary,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}

package com.acme.finance.fpna.scenario.template;

import com.acme.finance.kit.text.Text;

/** The record of a scenario digest and its current status. */
public final class ScenarioDigest {
    private final String code;
    private String name;
    private String channel;
    private final double budget;
    private final boolean archived;
    private final String summary;
    private final String fiscalPeriod;
    private final String reviewer;
    private final String source;
    private ScenarioDigestStatus status;

    public ScenarioDigest(
            String code,
            String name,
            String channel,
            double budget,
            boolean archived,
            String summary,
            String fiscalPeriod,
            String reviewer,
            String source,
            ScenarioDigestStatus status) {
        this.code = code;
        this.name = name;
        this.channel = channel;
        this.budget = budget;
        this.archived = archived;
        this.summary = summary;
        this.fiscalPeriod = fiscalPeriod;
        this.reviewer = reviewer;
        this.source = source;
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

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getBudget() {
        return budget;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getSummary() {
        return summary;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getSource() {
        return source;
    }

    public ScenarioDigestStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioDigestStatus status) {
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

    public boolean canMoveTo(ScenarioDigestStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == ScenarioDigestStatus.PUBLISHED || next == ScenarioDigestStatus.RETIRED;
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

    public void moveTo(ScenarioDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "scenario digest", code);
    }

    public double measuredValue() {
        return budget;
    }

    public ScenarioDigest copy() {
        return new ScenarioDigest(
                code,
                name,
                channel,
                budget,
                archived,
                summary,
                fiscalPeriod,
                reviewer,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}

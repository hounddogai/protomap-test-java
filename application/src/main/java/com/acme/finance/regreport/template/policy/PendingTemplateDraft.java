package com.acme.finance.regreport.template.policy;

import com.acme.finance.kit.text.Text;

/** A pending template draft as the template team keeps it. */
public final class PendingTemplateDraft {
    private String code;
    private String title;
    private String channel;
    private final String summary;
    private final String description;
    private final double cost;
    private PendingTemplateDraftStatus status;

    public PendingTemplateDraft(
            String code,
            String title,
            String channel,
            String summary,
            String description,
            double cost,
            PendingTemplateDraftStatus status) {
        this.code = code;
        this.title = title;
        this.channel = channel;
        this.summary = summary;
        this.description = description;
        this.cost = cost;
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

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getSummary() {
        return summary;
    }

    public String getDescription() {
        return description;
    }

    public double getCost() {
        return cost;
    }

    public PendingTemplateDraftStatus getStatus() {
        return status;
    }

    public void setStatus(PendingTemplateDraftStatus status) {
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

    public boolean canMoveTo(PendingTemplateDraftStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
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
                return next == PendingTemplateDraftStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PendingTemplateDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending template draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double measuredValue() {
        return cost;
    }

    public PendingTemplateDraft copy() {
        return new PendingTemplateDraft(code, title, channel, summary, description, cost, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}

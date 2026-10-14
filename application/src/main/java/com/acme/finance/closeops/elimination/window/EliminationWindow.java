package com.acme.finance.closeops.elimination.window;

import com.acme.finance.kit.text.Text;

/** The record of a elimination window and its current status. */
public final class EliminationWindow {
    private final String code;
    private final String name;
    private final double margin;
    private final String contactEmail;
    private final String summary;
    private final boolean approved;
    private final String channel;
    private EliminationWindowStatus status;

    public EliminationWindow(
            String code,
            String name,
            double margin,
            String contactEmail,
            String summary,
            boolean approved,
            String channel,
            EliminationWindowStatus status) {
        this.code = code;
        this.name = name;
        this.margin = margin;
        this.contactEmail = contactEmail;
        this.summary = summary;
        this.approved = approved;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getMargin() {
        return margin;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getSummary() {
        return summary;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getChannel() {
        return channel;
    }

    public EliminationWindowStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationWindowStatus status) {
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

    public boolean canMoveTo(EliminationWindowStatus next) {
        switch (status) {
            case OPEN -> {
                return next == EliminationWindowStatus.ARCHIVED;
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
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(EliminationWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return margin;
    }

    public EliminationWindow copy() {
        return new EliminationWindow(code, name, margin, contactEmail, summary, approved, channel, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}

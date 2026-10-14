package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.kit.text.Text;

/** The record of a default scenario proposal and its current status. */
public final class DefaultScenarioProposal {
    private final String code;
    private final String title;
    private final String contactEmail;
    private int createdAt;
    private final int retries;
    private DefaultScenarioProposalStatus status;

    public DefaultScenarioProposal(
            String code,
            String title,
            String contactEmail,
            int createdAt,
            int retries,
            DefaultScenarioProposalStatus status) {
        this.code = code;
        this.title = title;
        this.contactEmail = contactEmail;
        this.createdAt = createdAt;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getRetries() {
        return retries;
    }

    public DefaultScenarioProposalStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultScenarioProposalStatus status) {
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

    public boolean canMoveTo(DefaultScenarioProposalStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == DefaultScenarioProposalStatus.PUBLISHED;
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

    public void moveTo(DefaultScenarioProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default scenario proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedLoad() {
        return Math.round(((double) retries + (double) createdAt) * 100.0) / 100.0;
    }

    public DefaultScenarioProposal copy() {
        return new DefaultScenarioProposal(code, title, contactEmail, createdAt, retries, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.kit.text.Text;

/** A covenant request as the covenant team keeps it. */
public final class CovenantRequest {
    private String code;
    private String label;
    private final boolean approved;
    private int revision;
    private final String channel;
    private String title;
    private final String description;
    private final String name;
    private CovenantRequestStatus status;

    public CovenantRequest(
            String code,
            String label,
            boolean approved,
            int revision,
            String channel,
            String title,
            String description,
            String name,
            CovenantRequestStatus status) {
        this.code = code;
        this.label = label;
        this.approved = approved;
        this.revision = revision;
        this.channel = channel;
        this.title = title;
        this.description = description;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getChannel() {
        return channel;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public String getName() {
        return name;
    }

    public CovenantRequestStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantRequestStatus status) {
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

    public boolean canMoveTo(CovenantRequestStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CovenantRequestStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == CovenantRequestStatus.PUBLISHED || next == CovenantRequestStatus.RETIRED;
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

    public void moveTo(CovenantRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "covenant request", code);
    }

    public double measuredValue() {
        return (double) revision;
    }

    public CovenantRequest copy() {
        return new CovenantRequest(code, label, approved, revision, channel, title, description, name, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}

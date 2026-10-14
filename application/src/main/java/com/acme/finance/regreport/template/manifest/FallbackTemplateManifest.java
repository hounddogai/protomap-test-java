package com.acme.finance.regreport.template.manifest;

import com.acme.finance.kit.text.Text;

/** A fallback template manifest. Its code is unique within a tenant. */
public final class FallbackTemplateManifest {
    private String code;
    private String label;
    private int attempts;
    private String summary;
    private final String channel;
    private final boolean archived;
    private final String title;
    private FallbackTemplateManifestStatus status;

    public FallbackTemplateManifest(
            String code,
            String label,
            int attempts,
            String summary,
            String channel,
            boolean archived,
            String title,
            FallbackTemplateManifestStatus status) {
        this.code = code;
        this.label = label;
        this.attempts = attempts;
        this.summary = summary;
        this.channel = channel;
        this.archived = archived;
        this.title = title;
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

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getChannel() {
        return channel;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getTitle() {
        return title;
    }

    public FallbackTemplateManifestStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackTemplateManifestStatus status) {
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

    public boolean canMoveTo(FallbackTemplateManifestStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == FallbackTemplateManifestStatus.APPROVED || next == FallbackTemplateManifestStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == FallbackTemplateManifestStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackTemplateManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback template manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "fallback template manifest", code);
    }

    public double measuredValue() {
        return (double) attempts;
    }

    public FallbackTemplateManifest copy() {
        return new FallbackTemplateManifest(code, label, attempts, summary, channel, archived, title, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}

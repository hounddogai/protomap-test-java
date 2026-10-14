package com.acme.finance.regreport.template.preference;

import com.acme.finance.kit.text.Text;

/** One template preference, with what the planners need to act on it. */
public final class TemplatePreference {
    private String code;
    private String title;
    private String summary;
    private final int attempts;
    private String source;
    private final String externalRef;
    private TemplatePreferenceStatus status;

    public TemplatePreference(
            String code,
            String title,
            String summary,
            int attempts,
            String source,
            String externalRef,
            TemplatePreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.attempts = attempts;
        this.source = source;
        this.externalRef = externalRef;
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

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public TemplatePreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(TemplatePreferenceStatus status) {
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

    public boolean canMoveTo(TemplatePreferenceStatus next) {
        switch (status) {
            case CREATED -> {
                return next == TemplatePreferenceStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == TemplatePreferenceStatus.PUBLISHED;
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

    public void moveTo(TemplatePreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return (double) attempts;
    }

    public TemplatePreference copy() {
        return new TemplatePreference(code, title, summary, attempts, source, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
